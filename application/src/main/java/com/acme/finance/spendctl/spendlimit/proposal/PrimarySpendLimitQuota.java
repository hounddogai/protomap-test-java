package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One primary spend limit quota, with what the planners need to act on it. */
public final class PrimarySpendLimitQuota {
    private String code;
    private String name;
    private final int graceDays;
    private final List<String> tags;
    private final double weight;
    private String ownerId;
    private final String label;
    private final String entityCode;
    private final int priority;
    private PrimarySpendLimitQuotaStatus status;

    public PrimarySpendLimitQuota(
            String code,
            String name,
            int graceDays,
            List<String> tags,
            double weight,
            String ownerId,
            String label,
            String entityCode,
            int priority,
            PrimarySpendLimitQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.tags = tags;
        this.weight = weight;
        this.ownerId = ownerId;
        this.label = label;
        this.entityCode = entityCode;
        this.priority = priority;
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

    public int getGraceDays() {
        return graceDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getWeight() {
        return weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getPriority() {
        return priority;
    }

    public PrimarySpendLimitQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySpendLimitQuotaStatus status) {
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

    public boolean canMoveTo(PrimarySpendLimitQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimarySpendLimitQuotaStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimarySpendLimitQuotaStatus.DRAINING || next == PrimarySpendLimitQuotaStatus.STOPPED;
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

    public void moveTo(PrimarySpendLimitQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary spend limit quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round(((double) graceDays + weight) * 100.0) / 100.0;
    }

    public PrimarySpendLimitQuota copy() {
        return new PrimarySpendLimitQuota(
                code,
                name,
                graceDays,
                tags,
                weight,
                ownerId,
                label,
                entityCode,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
