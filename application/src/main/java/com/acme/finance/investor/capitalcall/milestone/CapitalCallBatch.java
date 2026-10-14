package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One capital call batch, with what the planners need to act on it. */
public final class CapitalCallBatch {
    private String code;
    private String title;
    private final int graceDays;
    private int quantity;
    private final String entityCode;
    private final List<String> tags;
    private final int sequence;
    private double interestRate;
    private final int attempts;
    private final int valueDate;
    private CapitalCallBatchStatus status;

    public CapitalCallBatch(
            String code,
            String title,
            int graceDays,
            int quantity,
            String entityCode,
            List<String> tags,
            int sequence,
            double interestRate,
            int attempts,
            int valueDate,
            CapitalCallBatchStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.quantity = quantity;
        this.entityCode = entityCode;
        this.tags = tags;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.valueDate = valueDate;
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

    public int getGraceDays() {
        return graceDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CapitalCallBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallBatchStatus status) {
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

    public boolean canMoveTo(CapitalCallBatchStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CapitalCallBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round(((double) quantity + (double) sequence) * 100.0) / 100.0;
    }

    public CapitalCallBatch copy() {
        return new CapitalCallBatch(
                code,
                title,
                graceDays,
                quantity,
                entityCode,
                tags,
                sequence,
                interestRate,
                attempts,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
