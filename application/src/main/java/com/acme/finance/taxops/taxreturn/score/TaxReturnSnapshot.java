package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;

/** A tax return snapshot as the tax return team keeps it. */
public final class TaxReturnSnapshot {
    private final String code;
    private String name;
    private final double taxRate;
    private final double ratio;
    private String locale;
    private int batchSize;
    private int windowDays;
    private TaxReturnSnapshotStatus status;

    public TaxReturnSnapshot(
            String code,
            String name,
            double taxRate,
            double ratio,
            String locale,
            int batchSize,
            int windowDays,
            TaxReturnSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.ratio = ratio;
        this.locale = locale;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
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

    public double getTaxRate() {
        return taxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public TaxReturnSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnSnapshotStatus status) {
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

    public boolean canMoveTo(TaxReturnSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxReturnSnapshotStatus.REVOKED || next == TaxReturnSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round((taxRate + ratio) * 100.0) / 100.0;
    }

    public TaxReturnSnapshot copy() {
        return new TaxReturnSnapshot(code, name, taxRate, ratio, locale, batchSize, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
