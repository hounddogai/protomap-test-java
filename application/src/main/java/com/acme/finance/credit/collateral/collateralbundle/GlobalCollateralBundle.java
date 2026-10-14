package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.text.Text;

/** One global collateral bundle, with what the planners need to act on it. */
public final class GlobalCollateralBundle {
    private final String code;
    private final String title;
    private final int retries;
    private final String fiscalPeriod;
    private final int capacity;
    private final String counterparty;
    private GlobalCollateralBundleStatus status;

    public GlobalCollateralBundle(
            String code,
            String title,
            int retries,
            String fiscalPeriod,
            int capacity,
            String counterparty,
            GlobalCollateralBundleStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
        this.capacity = capacity;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public GlobalCollateralBundleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCollateralBundleStatus status) {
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

    public boolean canMoveTo(GlobalCollateralBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == GlobalCollateralBundleStatus.DONE;
            }
            case RUNNING -> {
                return next == GlobalCollateralBundleStatus.DONE || next == GlobalCollateralBundleStatus.FAILED;
            }
            case DONE -> {
                return next == GlobalCollateralBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalCollateralBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global collateral bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global collateral bundle", code);
    }

    public double netTotal() {
        return Math.round(((double) capacity - (double) retries) * 100.0) / 100.0;
    }

    public GlobalCollateralBundle copy() {
        return new GlobalCollateralBundle(code, title, retries, fiscalPeriod, capacity, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
