package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a credit line batch and its current status. */
public final class CreditLineBatch {
    private final String code;
    private final String title;
    private final List<String> tags;
    private final String label;
    private final int capacity;
    private final double threshold;
    private final double minimum;
    private final int valueDate;
    private final double discount;
    private final double rate;
    private CreditLineBatchStatus status;

    public CreditLineBatch(
            String code,
            String title,
            List<String> tags,
            String label,
            int capacity,
            double threshold,
            double minimum,
            int valueDate,
            double discount,
            double rate,
            CreditLineBatchStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.label = label;
        this.capacity = capacity;
        this.threshold = threshold;
        this.minimum = minimum;
        this.valueDate = valueDate;
        this.discount = discount;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public CreditLineBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineBatchStatus status) {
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

    public boolean canMoveTo(CreditLineBatchStatus next) {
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
                return next == CreditLineBatchStatus.ACTIVE || next == CreditLineBatchStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CreditLineBatchStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((discount + (double) capacity) * 100.0) / 100.0;
    }

    public CreditLineBatch copy() {
        return new CreditLineBatch(
                code,
                title,
                tags,
                label,
                capacity,
                threshold,
                minimum,
                valueDate,
                discount,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
