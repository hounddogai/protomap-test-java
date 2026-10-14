package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;

/** The record of a period close score and its current status. */
public final class PeriodCloseScore {
    private String code;
    private String name;
    private final int valueDate;
    private int graceDays;
    private final boolean approved;
    private final double margin;
    private PeriodCloseScoreStatus status;

    public PeriodCloseScore(
            String code,
            String name,
            int valueDate,
            int graceDays,
            boolean approved,
            double margin,
            PeriodCloseScoreStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.graceDays = graceDays;
        this.approved = approved;
        this.margin = margin;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMargin() {
        return margin;
    }

    public PeriodCloseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseScoreStatus status) {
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

    public boolean canMoveTo(PeriodCloseScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PeriodCloseScoreStatus.SUSPENDED || next == PeriodCloseScoreStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) valueDate - (double) graceDays) * 100.0) / 100.0;
    }

    public PeriodCloseScore copy() {
        return new PeriodCloseScore(code, name, valueDate, graceDays, approved, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
