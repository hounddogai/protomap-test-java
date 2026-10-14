package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;

/** The record of a tiered filing entry and its current status. */
public final class TieredFilingEntry {
    private final String code;
    private final String title;
    private final int limit;
    private final boolean visible;
    private final String glAccount;
    private final int batchSize;
    private TieredFilingEntryStatus status;

    public TieredFilingEntry(
            String code,
            String title,
            int limit,
            boolean visible,
            String glAccount,
            int batchSize,
            TieredFilingEntryStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.visible = visible;
        this.glAccount = glAccount;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public TieredFilingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(TieredFilingEntryStatus status) {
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

    public boolean canMoveTo(TieredFilingEntryStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredFilingEntryStatus.QUEUED || next == TieredFilingEntryStatus.RUNNING;
            }
            case QUEUED -> {
                return next == TieredFilingEntryStatus.DONE || next == TieredFilingEntryStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredFilingEntryStatus.DONE;
            }
            case DONE -> {
                return next == TieredFilingEntryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredFilingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered filing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered filing entry", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) limit + (double) batchSize) * 100.0) / 100.0;
    }

    public TieredFilingEntry copy() {
        return new TieredFilingEntry(code, title, limit, visible, glAccount, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
