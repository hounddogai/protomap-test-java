package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A tax return batch. Its code is unique within a tenant. */
public final class TaxReturnBatch {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final boolean pinned;
    private final String reviewer;
    private final double amount;
    private TaxReturnBatchStatus status;

    public TaxReturnBatch(
            String code,
            String label,
            List<String> tags,
            boolean pinned,
            String reviewer,
            double amount,
            TaxReturnBatchStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public TaxReturnBatchStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnBatchStatus status) {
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

    public boolean canMoveTo(TaxReturnBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxReturnBatchStatus.REVOKED || next == TaxReturnBatchStatus.EXPIRED;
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

    public void moveTo(TaxReturnBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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
        return amount;
    }

    public TaxReturnBatch copy() {
        return new TaxReturnBatch(code, label, tags, pinned, reviewer, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
