package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A weighted sweep variance as the sweep team keeps it. */
public final class WeightedSweepVariance {
    private final String code;
    private String title;
    private final int bookingDate;
    private final double cost;
    private final String counterparty;
    private final List<String> tags;
    private String category;
    private final String name;
    private final double rate;
    private final boolean archived;
    private final int quantity;
    private WeightedSweepVarianceStatus status;

    public WeightedSweepVariance(
            String code,
            String title,
            int bookingDate,
            double cost,
            String counterparty,
            List<String> tags,
            String category,
            String name,
            double rate,
            boolean archived,
            int quantity,
            WeightedSweepVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.cost = cost;
        this.counterparty = counterparty;
        this.tags = tags;
        this.category = category;
        this.name = name;
        this.rate = rate;
        this.archived = archived;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getQuantity() {
        return quantity;
    }

    public WeightedSweepVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSweepVarianceStatus status) {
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

    public boolean canMoveTo(WeightedSweepVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedSweepVarianceStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == WeightedSweepVarianceStatus.EXPIRED;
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

    public void moveTo(WeightedSweepVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted sweep variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted sweep variance", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(cost * (double) quantity * 100.0) / 100.0;
    }

    public WeightedSweepVariance copy() {
        return new WeightedSweepVariance(
                code,
                title,
                bookingDate,
                cost,
                counterparty,
                tags,
                category,
                name,
                rate,
                archived,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
