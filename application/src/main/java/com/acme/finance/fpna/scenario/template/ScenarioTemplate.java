package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;

/** A scenario template. Its code is unique within a tenant. */
public final class ScenarioTemplate {
    private final String code;
    private final String title;
    private final String category;
    private final String invoiceRef;
    private final double threshold;
    private final String notes;
    private final String ownerId;
    private final String summary;
    private ScenarioTemplateStatus status;

    public ScenarioTemplate(
            String code,
            String title,
            String category,
            String invoiceRef,
            double threshold,
            String notes,
            String ownerId,
            String summary,
            ScenarioTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.invoiceRef = invoiceRef;
        this.threshold = threshold;
        this.notes = notes;
        this.ownerId = ownerId;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getNotes() {
        return notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSummary() {
        return summary;
    }

    public ScenarioTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScenarioTemplateStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScenarioTemplateStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return threshold;
    }

    public ScenarioTemplate copy() {
        return new ScenarioTemplate(code, title, category, invoiceRef, threshold, notes, ownerId, summary, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
