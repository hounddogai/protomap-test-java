package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.text.Text;

/** One schedule claim, with what the planners need to act on it. */
public final class ScheduleClaim {
    private String code;
    private final String title;
    private String checksum;
    private final String ledgerCode;
    private final String phone;
    private final boolean visible;
    private double interestRate;
    private final String name;
    private final int priority;
    private ScheduleClaimStatus status;

    public ScheduleClaim(
            String code,
            String title,
            String checksum,
            String ledgerCode,
            String phone,
            boolean visible,
            double interestRate,
            String name,
            int priority,
            ScheduleClaimStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.ledgerCode = ledgerCode;
        this.phone = phone;
        this.visible = visible;
        this.interestRate = interestRate;
        this.name = name;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public ScheduleClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleClaimStatus status) {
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

    public boolean canMoveTo(ScheduleClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduleClaimStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ScheduleClaimStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduleClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(((double) priority + interestRate) * 100.0) / 100.0;
    }

    public ScheduleClaim copy() {
        return new ScheduleClaim(
                code,
                title,
                checksum,
                ledgerCode,
                phone,
                visible,
                interestRate,
                name,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
