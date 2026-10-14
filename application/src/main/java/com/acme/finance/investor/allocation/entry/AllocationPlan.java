package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;

/** The record of a allocation plan and its current status. */
public final class AllocationPlan {
    private final String code;
    private final String title;
    private final boolean active;
    private final String externalRef;
    private int revision;
    private final double taxRate;
    private final double maximum;
    private final String contactEmail;
    private final double rate;
    private AllocationPlanStatus status;

    public AllocationPlan(
            String code,
            String title,
            boolean active,
            String externalRef,
            int revision,
            double taxRate,
            double maximum,
            String contactEmail,
            double rate,
            AllocationPlanStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.externalRef = externalRef;
        this.revision = revision;
        this.taxRate = taxRate;
        this.maximum = maximum;
        this.contactEmail = contactEmail;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRate() {
        return rate;
    }

    public AllocationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPlanStatus status) {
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

    public boolean canMoveTo(AllocationPlanStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AllocationPlanStatus.PUBLISHED || next == AllocationPlanStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == AllocationPlanStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "allocation plan", code);
    }

    public double projectedLoad() {
        return Math.round(taxRate * maximum * 100.0) / 100.0;
    }

    public AllocationPlan copy() {
        return new AllocationPlan(
                code,
                title,
                active,
                externalRef,
                revision,
                taxRate,
                maximum,
                contactEmail,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
