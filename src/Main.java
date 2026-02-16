import controller.LivroController;
import repository.LivroRepository;
import repository.LivroRepositoryMemoria;
import service.LivroService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LivroRepository repository = new LivroRepositoryMemoria();
        LivroService service = new LivroService(repository);
        LivroController controller = new LivroController(service);
        controller.iniciarMenu();
    }
}