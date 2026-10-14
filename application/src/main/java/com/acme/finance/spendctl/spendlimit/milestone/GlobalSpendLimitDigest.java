package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A global spend limit digest. Its code is unique within a tenant. */
public final class GlobalSpendLimitDigest {
    private final String code;
    private final String title;
    private final int capacity;
    private final List<String> tags;
    private final String name;
    private final double weight;
    private final boolean active;
    private final double minimum;
    private GlobalSpendLimitDigestStatus status;

    public GlobalSpendLimitDigest(
            String code,
            String title,
            int capacity,
            List<String> tags,
            String name,
            double weight,
            boolean active,
            double minimum,
            GlobalSpendLimitDigestStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.tags = tags;
        this.name = name;
        this.weight = weight;
        this.active = active;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isActive() {
        return active;
    }

    public double getMinimum() {
        return minimum;
    }

    public GlobalSpendLimitDigestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalSpendLimitDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalSpendLimitDigestStatus.REJECTED || next == GlobalSpendLimitDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalSpendLimitDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global spend limit digest", code);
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
        return Math.round(weight * (double) capacity * 100.0) / 100.0;
    }

    public GlobalSpendLimitDigest copy() {
        return new GlobalSpendLimitDigest(code, title, capacity, tags, name, weight, active, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
