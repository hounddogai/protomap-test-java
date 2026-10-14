package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;

/** A period close audit as the period close team keeps it. */
public final class PeriodCloseAudit {
    private final String code;
    private final String name;
    private final String externalRef;
    private final double weight;
    private final double minimum;
    private final String glAccount;
    private final String description;
    private int graceDays;
    private PeriodCloseAuditStatus status;

    public PeriodCloseAudit(
            String code,
            String name,
            String externalRef,
            double weight,
            double minimum,
            String glAccount,
            String description,
            int graceDays,
            PeriodCloseAuditStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.weight = weight;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.description = description;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public PeriodCloseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PeriodCloseAuditStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round((minimum - (double) graceDays) * 100.0) / 100.0;
    }

    public PeriodCloseAudit copy() {
        return new PeriodCloseAudit(
                code,
                name,
                externalRef,
                weight,
                minimum,
                glAccount,
                description,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
