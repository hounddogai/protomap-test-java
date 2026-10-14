package com.acme.finance.regreport.template.assignment;

public final class TemplateAssignments {
    private TemplateAssignments() {}

    /** Starts a template assignment in status open. */
    public static TemplateAssignment newTemplateAssignment(String code, String name) {
        return new TemplateAssignment(code, name, 0.0, 0.0, 0, 0, "", 0.0, TemplateAssignmentStatus.OPEN);
    }
}
