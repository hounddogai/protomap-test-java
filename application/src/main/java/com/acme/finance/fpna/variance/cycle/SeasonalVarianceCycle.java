package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;

/** One seasonal variance cycle, with what the planners need to act on it. */
public final class SeasonalVarianceCycle {
    private final String code;
    private String name;
    private final boolean visible;
    private final double minimum;
    private final String summary;
    private final int tenorDays;
    private String ledgerCode;
    private SeasonalVarianceCycleStatus status;

    public SeasonalVarianceCycle(
            String code,
            String name,
            boolean visible,
            double minimum,
            String summary,
            int tenorDays,
            String ledgerCode,
            SeasonalVarianceCycleStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.minimum = minimum;
        this.summary = summary;
        this.tenorDays = tenorDays;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSummary() {
        return summary;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public SeasonalVarianceCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalVarianceCycleStatus status) {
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

    public boolean canMoveTo(SeasonalVarianceCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalVarianceCycleStatus.PENDING;
            }
            case PENDING -> {
                return next == SeasonalVarianceCycleStatus.SUSPENDED;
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
                return next == SeasonalVarianceCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalVarianceCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal variance cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal variance cycle", code);
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * minimum * 100.0) / 100.0;
    }

    public SeasonalVarianceCycle copy() {
        return new SeasonalVarianceCycle(code, name, visible, minimum, summary, tenorDays, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
