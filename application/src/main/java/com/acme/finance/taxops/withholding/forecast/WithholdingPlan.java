package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.text.Text;

/** A withholding plan. Its code is unique within a tenant. */
public final class WithholdingPlan {
    private String code;
    private String name;
    private final boolean approved;
    private final double margin;
    private String summary;
    private WithholdingPlanStatus status;

    public WithholdingPlan(
            String code,
            String name,
            boolean approved,
            double margin,
            String summary,
            WithholdingPlanStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.margin = margin;
        this.summary = summary;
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

    public boolean isApproved() {
        return approved;
    }

    public double getMargin() {
        return margin;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public WithholdingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingPlanStatus status) {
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

    public boolean canMoveTo(WithholdingPlanStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WithholdingPlanStatus.VALIDATED || next == WithholdingPlanStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == WithholdingPlanStatus.PUBLISHED || next == WithholdingPlanStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == WithholdingPlanStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return margin;
    }

    public WithholdingPlan copy() {
        return new WithholdingPlan(code, name, approved, margin, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
