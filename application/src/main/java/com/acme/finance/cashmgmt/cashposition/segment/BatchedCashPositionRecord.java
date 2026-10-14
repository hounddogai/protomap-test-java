package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched cash position record as the cash position team keeps it. */
public final class BatchedCashPositionRecord {
    private final String code;
    private final String title;
    private final int quantity;
    private final List<String> tags;
    private final String summary;
    private final String notes;
    private final String fiscalPeriod;
    private BatchedCashPositionRecordStatus status;

    public BatchedCashPositionRecord(
            String code,
            String title,
            int quantity,
            List<String> tags,
            String summary,
            String notes,
            String fiscalPeriod,
            BatchedCashPositionRecordStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.tags = tags;
        this.summary = summary;
        this.notes = notes;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSummary() {
        return summary;
    }

    public String getNotes() {
        return notes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public BatchedCashPositionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCashPositionRecordStatus status) {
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

    public boolean canMoveTo(BatchedCashPositionRecordStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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
                return next == BatchedCashPositionRecordStatus.CLOSED;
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

    public void moveTo(BatchedCashPositionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched cash position record %s cannot move from %s to %s", code, status, next));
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

    public double measuredValue() {
        return (double) quantity;
    }

    public BatchedCashPositionRecord copy() {
        return new BatchedCashPositionRecord(code, title, quantity, tags, summary, notes, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
