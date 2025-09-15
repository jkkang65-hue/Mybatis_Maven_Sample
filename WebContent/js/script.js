function writeSave() {
	var writeform = document.writeform;

	if (!writeform.name.value) {
		alert("이름을 입력하세요.");
		
		writeform.name.focus();
		
		return false;
	}
};