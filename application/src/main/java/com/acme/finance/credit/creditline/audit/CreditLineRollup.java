package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A credit line rollup. Its code is unique within a tenant. */
public final class CreditLineRollup {
    private String code;
    private String name;
    private String notes;
    private double threshold;
    private final int quantity;
    private final List<String> tags;
    private final String channel;
    private int updatedAt;
    private final int valueDate;
    private CreditLineRollupStatus status;

    public CreditLineRollup(
            String code,
            String name,
            String notes,
            double threshold,
            int quantity,
            List<String> tags,
            String channel,
            int updatedAt,
            int valueDate,
            CreditLineRollupStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.threshold = threshold;
        this.quantity = quantity;
        this.tags = tags;
        this.channel = channel;
        this.updatedAt = updatedAt;
        this.valueDate = valueDate;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChannel() {
        return channel;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CreditLineRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineRollupStatus status) {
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

    public boolean canMoveTo(CreditLineRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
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
                    case REOPENED -> {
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

    public void moveTo(CreditLineRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round((double) updatedAt * (double) valueDate * 100.0) / 100.0;
    }

    public CreditLineRollup copy() {
        return new CreditLineRollup(
                code,
                name,
                notes,
                threshold,
                quantity,
                tags,
                channel,
                updatedAt,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
