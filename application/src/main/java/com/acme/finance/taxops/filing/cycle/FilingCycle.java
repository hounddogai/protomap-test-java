package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;

/** A filing cycle. Its code is unique within a tenant. */
public final class FilingCycle {
    private String code;
    private final String label;
    private final String ledgerCode;
    private int graceDays;
    private double exposure;
    private FilingCycleStatus status;

    public FilingCycle(
            String code,
            String label,
            String ledgerCode,
            int graceDays,
            double exposure,
            FilingCycleStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.graceDays = graceDays;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public FilingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingCycleStatus status) {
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

    public boolean canMoveTo(FilingCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FilingCycleStatus.SUSPENDED || next == FilingCycleStatus.CLOSED;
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

    public void moveTo(FilingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing cycle", code);
    }

    public double weightedVolume() {
        return Math.round((double) graceDays * exposure * 100.0) / 100.0;
    }

    public FilingCycle copy() {
        return new FilingCycle(code, label, ledgerCode, graceDays, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
