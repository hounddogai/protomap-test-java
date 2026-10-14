package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One standalone price manifest, with what the planners need to act on it. */
public final class StandalonePriceManifest {
    private final String code;
    private String title;
    private int revision;
    private final int capacity;
    private final double cost;
    private final List<String> tags;
    private final int bookingDate;
    private final double amount;
    private final double score;
    private String currency;
    private StandalonePriceManifestStatus status;

    public StandalonePriceManifest(
            String code,
            String title,
            int revision,
            int capacity,
            double cost,
            List<String> tags,
            int bookingDate,
            double amount,
            double score,
            String currency,
            StandalonePriceManifestStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.capacity = capacity;
        this.cost = cost;
        this.tags = tags;
        this.bookingDate = bookingDate;
        this.amount = amount;
        this.score = score;
        this.currency = currency;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getCost() {
        return cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public double getScore() {
        return score;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public StandalonePriceManifestStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceManifestStatus status) {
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

    public boolean canMoveTo(StandalonePriceManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StandalonePriceManifestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == StandalonePriceManifestStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == StandalonePriceManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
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

    public double projectedValue() {
        return Math.round((score + (double) capacity) * 100.0) / 100.0;
    }

    public StandalonePriceManifest copy() {
        return new StandalonePriceManifest(
                code,
                title,
                revision,
                capacity,
                cost,
                tags,
                bookingDate,
                amount,
                score,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
