package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.text.Text;

/** A filing batch as the filing team keeps it. */
public final class FilingBatch {
    private String code;
    private String name;
    private final int batchSize;
    private String title;
    private double taxRate;
    private FilingBatchStatus status;

    public FilingBatch(
            String code,
            String name,
            int batchSize,
            String title,
            double taxRate,
            FilingBatchStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.title = title;
        this.taxRate = taxRate;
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

    public int getBatchSize() {
        return batchSize;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public FilingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingBatchStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FilingBatchStatus.RESOLVED || next == FilingBatchStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == FilingBatchStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing batch", code);
    }

    public double adjustedVolume() {
        return Math.round((double) batchSize * taxRate * 100.0) / 100.0;
    }

    public FilingBatch copy() {
        return new FilingBatch(code, name, batchSize, title, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
