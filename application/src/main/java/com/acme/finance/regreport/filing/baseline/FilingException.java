package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;

/** A filing exception. Its code is unique within a tenant. */
public final class FilingException {
    private String code;
    private final String label;
    private final String ledgerCode;
    private final double cost;
    private int windowDays;
    private double ceiling;
    private String region;
    private FilingExceptionStatus status;

    public FilingException(
            String code,
            String label,
            String ledgerCode,
            double cost,
            int windowDays,
            double ceiling,
            String region,
            FilingExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.windowDays = windowDays;
        this.ceiling = ceiling;
        this.region = region;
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

    public double getCost() {
        return cost;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public FilingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FilingExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingExceptionStatus.APPROVED || next == FilingExceptionStatus.REJECTED;
            }
            case APPROVED -> {
                return next == FilingExceptionStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FilingExceptionStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing exception", code);
    }

    public double effectiveVolume() {
        return Math.round(cost * ceiling * 100.0) / 100.0;
    }

    public FilingException copy() {
        return new FilingException(code, label, ledgerCode, cost, windowDays, ceiling, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
