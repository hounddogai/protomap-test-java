package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;

/** One performance obligation template, with what the planners need to act on it. */
public final class PerformanceObligationTemplate {
    private String code;
    private String label;
    private String phone;
    private String entityCode;
    private final String title;
    private final int quantity;
    private PerformanceObligationTemplateStatus status;

    public PerformanceObligationTemplate(
            String code,
            String label,
            String phone,
            String entityCode,
            String title,
            int quantity,
            PerformanceObligationTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.entityCode = entityCode;
        this.title = title;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public PerformanceObligationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PerformanceObligationTemplateStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PerformanceObligationTemplateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PerformanceObligationTemplate copy() {
        return new PerformanceObligationTemplate(code, label, phone, entityCode, title, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
