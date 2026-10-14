package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A withholding baseline as the withholding team keeps it. */
public final class WithholdingBaseline {
    private final String code;
    private final String name;
    private final List<String> tags;
    private final String ownerId;
    private final double rate;
    private final String entityCode;
    private final double minimum;
    private final int capacity;
    private WithholdingBaselineStatus status;

    public WithholdingBaseline(
            String code,
            String name,
            List<String> tags,
            String ownerId,
            double rate,
            String entityCode,
            double minimum,
            int capacity,
            WithholdingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.ownerId = ownerId;
        this.rate = rate;
        this.entityCode = entityCode;
        this.minimum = minimum;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getRate() {
        return rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public WithholdingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingBaselineStatus status) {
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

    public boolean canMoveTo(WithholdingBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == WithholdingBaselineStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double netLoad() {
        return Math.round(((double) capacity + minimum) * 100.0) / 100.0;
    }

    public WithholdingBaseline copy() {
        return new WithholdingBaseline(code, name, tags, ownerId, rate, entityCode, minimum, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
