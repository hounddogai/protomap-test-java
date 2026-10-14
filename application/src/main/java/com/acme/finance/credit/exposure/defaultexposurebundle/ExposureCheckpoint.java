package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One exposure checkpoint, with what the planners need to act on it. */
public final class ExposureCheckpoint {
    private final String code;
    private final String title;
    private final String region;
    private final int valueDate;
    private final String country;
    private final List<String> tags;
    private int createdAt;
    private final int bookingDate;
    private final int quantity;
    private final boolean active;
    private ExposureCheckpointStatus status;

    public ExposureCheckpoint(
            String code,
            String title,
            String region,
            int valueDate,
            String country,
            List<String> tags,
            int createdAt,
            int bookingDate,
            int quantity,
            boolean active,
            ExposureCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.valueDate = valueDate;
        this.country = country;
        this.tags = tags;
        this.createdAt = createdAt;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCountry() {
        return country;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isActive() {
        return active;
    }

    public ExposureCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureCheckpointStatus status) {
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

    public boolean canMoveTo(ExposureCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ExposureCheckpointStatus.GRANTED || next == ExposureCheckpointStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ExposureCheckpointStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ExposureCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ExposureCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "exposure checkpoint", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) valueDate - (double) quantity) * 100.0) / 100.0;
    }

    public ExposureCheckpoint copy() {
        return new ExposureCheckpoint(
                code,
                title,
                region,
                valueDate,
                country,
                tags,
                createdAt,
                bookingDate,
                quantity,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
