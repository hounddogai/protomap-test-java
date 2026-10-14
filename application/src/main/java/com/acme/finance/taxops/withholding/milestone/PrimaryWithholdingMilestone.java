package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;

/** One primary withholding milestone, with what the planners need to act on it. */
public final class PrimaryWithholdingMilestone {
    private final String code;
    private String label;
    private String entityCode;
    private final double ratio;
    private final String country;
    private final int limit;
    private final String glAccount;
    private int startsAt;
    private final String invoiceRef;
    private PrimaryWithholdingMilestoneStatus status;

    public PrimaryWithholdingMilestone(
            String code,
            String label,
            String entityCode,
            double ratio,
            String country,
            int limit,
            String glAccount,
            int startsAt,
            String invoiceRef,
            PrimaryWithholdingMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.ratio = ratio;
        this.country = country;
        this.limit = limit;
        this.glAccount = glAccount;
        this.startsAt = startsAt;
        this.invoiceRef = invoiceRef;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCountry() {
        return country;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PrimaryWithholdingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryWithholdingMilestoneStatus status) {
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

    public boolean canMoveTo(PrimaryWithholdingMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryWithholdingMilestoneStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PrimaryWithholdingMilestoneStatus.COMPLETED || next == PrimaryWithholdingMilestoneStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PrimaryWithholdingMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryWithholdingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary withholding milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) limit - ratio) * 100.0) / 100.0;
    }

    public PrimaryWithholdingMilestone copy() {
        return new PrimaryWithholdingMilestone(
                code,
                label,
                entityCode,
                ratio,
                country,
                limit,
                glAccount,
                startsAt,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
