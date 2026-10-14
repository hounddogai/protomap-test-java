package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;

/** A headcount plan template as the headcount plan team keeps it. */
public final class HeadcountPlanTemplate {
    private String code;
    private String name;
    private int updatedAt;
    private String description;
    private final double taxRate;
    private HeadcountPlanTemplateStatus status;

    public HeadcountPlanTemplate(
            String code,
            String name,
            int updatedAt,
            String description,
            double taxRate,
            HeadcountPlanTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.description = description;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public HeadcountPlanTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == HeadcountPlanTemplateStatus.ACTIVE || next == HeadcountPlanTemplateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == HeadcountPlanTemplateStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanTemplateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round(((double) updatedAt + taxRate) * 100.0) / 100.0;
    }

    public HeadcountPlanTemplate copy() {
        return new HeadcountPlanTemplate(code, name, updatedAt, description, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
