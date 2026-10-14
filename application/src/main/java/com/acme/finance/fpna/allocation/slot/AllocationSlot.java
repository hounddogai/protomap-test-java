package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;

/** One allocation slot, with what the planners need to act on it. */
public final class AllocationSlot {
    private final String code;
    private final String name;
    private final boolean active;
    private final String category;
    private final String fiscalPeriod;
    private final int attempts;
    private final double taxRate;
    private final double interestRate;
    private final boolean archived;
    private final int tenorDays;
    private int revision;
    private AllocationSlotStatus status;

    public AllocationSlot(
            String code,
            String name,
            boolean active,
            String category,
            String fiscalPeriod,
            int attempts,
            double taxRate,
            double interestRate,
            boolean archived,
            int tenorDays,
            int revision,
            AllocationSlotStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.archived = archived;
        this.tenorDays = tenorDays;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public AllocationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSlotStatus status) {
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

    public boolean canMoveTo(AllocationSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AllocationSlotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round(((double) revision - taxRate) * 100.0) / 100.0;
    }

    public AllocationSlot copy() {
        return new AllocationSlot(
                code,
                name,
                active,
                category,
                fiscalPeriod,
                attempts,
                taxRate,
                interestRate,
                archived,
                tenorDays,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
