package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;

/** A global withholding threshold as the withholding team keeps it. */
public final class GlobalWithholdingThreshold {
    private String code;
    private final String name;
    private final int durationMinutes;
    private String ledgerCode;
    private final int priority;
    private String source;
    private final double minimum;
    private GlobalWithholdingThresholdStatus status;

    public GlobalWithholdingThreshold(
            String code,
            String name,
            int durationMinutes,
            String ledgerCode,
            int priority,
            String source,
            double minimum,
            GlobalWithholdingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.ledgerCode = ledgerCode;
        this.priority = priority;
        this.source = source;
        this.minimum = minimum;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getPriority() {
        return priority;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getMinimum() {
        return minimum;
    }

    public GlobalWithholdingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalWithholdingThresholdStatus status) {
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

    public boolean canMoveTo(GlobalWithholdingThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == GlobalWithholdingThresholdStatus.DONE || next == GlobalWithholdingThresholdStatus.FAILED;
            }
            case RUNNING -> {
                return next == GlobalWithholdingThresholdStatus.FAILED;
            }
            case DONE -> {
                return next == GlobalWithholdingThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalWithholdingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global withholding threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes + minimum) * 100.0) / 100.0;
    }

    public GlobalWithholdingThreshold copy() {
        return new GlobalWithholdingThreshold(
                code,
                name,
                durationMinutes,
                ledgerCode,
                priority,
                source,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
