package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;

/** A plan version template. Its code is unique within a tenant. */
public final class PlanVersionTemplate {
    private final String code;
    private final String title;
    private final String name;
    private final double weight;
    private final double rate;
    private final int valueDate;
    private PlanVersionTemplateStatus status;

    public PlanVersionTemplate(
            String code,
            String title,
            String name,
            double weight,
            double rate,
            int valueDate,
            PlanVersionTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.weight = weight;
        this.rate = rate;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getRate() {
        return rate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PlanVersionTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionTemplateStatus status) {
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

    public boolean canMoveTo(PlanVersionTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PlanVersionTemplateStatus.RESOLVED || next == PlanVersionTemplateStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PlanVersionTemplateStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PlanVersionTemplateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round((weight + rate) * 100.0) / 100.0;
    }

    public PlanVersionTemplate copy() {
        return new PlanVersionTemplate(code, title, name, weight, rate, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
