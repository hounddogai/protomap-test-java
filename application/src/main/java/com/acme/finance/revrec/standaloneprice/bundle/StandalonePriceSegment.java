package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A standalone price segment. Its code is unique within a tenant. */
public final class StandalonePriceSegment {
    private final String code;
    private String name;
    private String summary;
    private final double interestRate;
    private int startsAt;
    private final double discount;
    private final boolean active;
    private final List<String> tags;
    private final double budget;
    private final String description;
    private final double fxRate;
    private StandalonePriceSegmentStatus status;

    public StandalonePriceSegment(
            String code,
            String name,
            String summary,
            double interestRate,
            int startsAt,
            double discount,
            boolean active,
            List<String> tags,
            double budget,
            String description,
            double fxRate,
            StandalonePriceSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
        this.discount = discount;
        this.active = active;
        this.tags = tags;
        this.budget = budget;
        this.description = description;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isActive() {
        return active;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public String getDescription() {
        return description;
    }

    public double getFxRate() {
        return fxRate;
    }

    public StandalonePriceSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceSegmentStatus status) {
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

    public boolean canMoveTo(StandalonePriceSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StandalonePriceSegmentStatus.RESOLVED || next == StandalonePriceSegmentStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == StandalonePriceSegmentStatus.RESOLVED || next == StandalonePriceSegmentStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == StandalonePriceSegmentStatus.REOPENED || next == StandalonePriceSegmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == StandalonePriceSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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
        return Math.round((interestRate - (double) startsAt) * 100.0) / 100.0;
    }

    public StandalonePriceSegment copy() {
        return new StandalonePriceSegment(
                code,
                name,
                summary,
                interestRate,
                startsAt,
                discount,
                active,
                tags,
                budget,
                description,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
