package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped filing batch. Its code is unique within a tenant. */
public final class CappedFilingBatch {
    private final String code;
    private final String title;
    private final double fxRate;
    private final List<String> tags;
    private final int bookingDate;
    private final int sequence;
    private CappedFilingBatchStatus status;

    public CappedFilingBatch(
            String code,
            String title,
            double fxRate,
            List<String> tags,
            int bookingDate,
            int sequence,
            CappedFilingBatchStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.tags = tags;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public CappedFilingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CappedFilingBatchStatus status) {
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

    public boolean canMoveTo(CappedFilingBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedFilingBatchStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CappedFilingBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedFilingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped filing batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round((double) sequence * (double) bookingDate * 100.0) / 100.0;
    }

    public CappedFilingBatch copy() {
        return new CappedFilingBatch(code, title, fxRate, tags, bookingDate, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
