package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;

/** One primary lease budget, with what the planners need to act on it. */
public final class PrimaryLeaseBudget {
    private String code;
    private final String title;
    private final double exposure;
    private int windowDays;
    private final String label;
    private final boolean visible;
    private final int priority;
    private final String counterparty;
    private final String checksum;
    private PrimaryLeaseBudgetStatus status;

    public PrimaryLeaseBudget(
            String code,
            String title,
            double exposure,
            int windowDays,
            String label,
            boolean visible,
            int priority,
            String counterparty,
            String checksum,
            PrimaryLeaseBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.windowDays = windowDays;
        this.label = label;
        this.visible = visible;
        this.priority = priority;
        this.counterparty = counterparty;
        this.checksum = checksum;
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

    public double getExposure() {
        return exposure;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getPriority() {
        return priority;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChecksum() {
        return checksum;
    }

    public PrimaryLeaseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLeaseBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryLeaseBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryLeaseBudgetStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PrimaryLeaseBudgetStatus.REVOKED || next == PrimaryLeaseBudgetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PrimaryLeaseBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryLeaseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary lease budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((exposure - (double) windowDays) * 100.0) / 100.0;
    }

    public PrimaryLeaseBudget copy() {
        return new PrimaryLeaseBudget(
                code,
                title,
                exposure,
                windowDays,
                label,
                visible,
                priority,
                counterparty,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
