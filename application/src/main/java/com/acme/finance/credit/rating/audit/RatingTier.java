package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a rating tier and its current status. */
public final class RatingTier {
    private final String code;
    private final String name;
    private final double ceiling;
    private final boolean approved;
    private final List<String> tags;
    private final double taxRate;
    private int endsAt;
    private final int valueDate;
    private RatingTierStatus status;

    public RatingTier(
            String code,
            String name,
            double ceiling,
            boolean approved,
            List<String> tags,
            double taxRate,
            int endsAt,
            int valueDate,
            RatingTierStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.approved = approved;
        this.tags = tags;
        this.taxRate = taxRate;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isApproved() {
        return approved;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public RatingTierStatus getStatus() {
        return status;
    }

    public void setStatus(RatingTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingTierStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RatingTierStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rating tier", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round((double) valueDate * (double) endsAt * 100.0) / 100.0;
    }

    public RatingTier copy() {
        return new RatingTier(code, name, ceiling, approved, tags, taxRate, endsAt, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
