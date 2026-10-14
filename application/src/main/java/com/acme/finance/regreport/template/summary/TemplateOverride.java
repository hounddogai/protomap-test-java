package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;

/** One template override, with what the planners need to act on it. */
public final class TemplateOverride {
    private final String code;
    private String label;
    private final String invoiceRef;
    private int durationMinutes;
    private final boolean approved;
    private final double ratio;
    private TemplateOverrideStatus status;

    public TemplateOverride(
            String code,
            String label,
            String invoiceRef,
            int durationMinutes,
            boolean approved,
            double ratio,
            TemplateOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.durationMinutes = durationMinutes;
        this.approved = approved;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRatio() {
        return ratio;
    }

    public TemplateOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TemplateOverrideStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == TemplateOverrideStatus.PUBLISHED || next == TemplateOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == TemplateOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TemplateOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "template override", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) durationMinutes - ratio) * 100.0) / 100.0;
    }

    public TemplateOverride copy() {
        return new TemplateOverride(code, label, invoiceRef, durationMinutes, approved, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
