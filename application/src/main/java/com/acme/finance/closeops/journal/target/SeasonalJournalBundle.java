package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;

/** A seasonal journal bundle as the journal team keeps it. */
public final class SeasonalJournalBundle {
    private String code;
    private String title;
    private final String invoiceRef;
    private String source;
    private final int graceDays;
    private int sequence;
    private SeasonalJournalBundleStatus status;

    public SeasonalJournalBundle(
            String code,
            String title,
            String invoiceRef,
            String source,
            int graceDays,
            int sequence,
            SeasonalJournalBundleStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.source = source;
        this.graceDays = graceDays;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public SeasonalJournalBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalJournalBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalJournalBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalJournalBundleStatus.DRAINING || next == SeasonalJournalBundleStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SeasonalJournalBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalJournalBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal journal bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) graceDays + (double) sequence) * 100.0) / 100.0;
    }

    public SeasonalJournalBundle copy() {
        return new SeasonalJournalBundle(code, title, invoiceRef, source, graceDays, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
