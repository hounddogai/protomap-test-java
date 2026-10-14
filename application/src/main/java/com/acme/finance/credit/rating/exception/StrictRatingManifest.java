package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;

/** One strict rating manifest, with what the planners need to act on it. */
public final class StrictRatingManifest {
    private final String code;
    private final String title;
    private final int capacity;
    private final int quantity;
    private final String source;
    private final int batchSize;
    private final String channel;
    private final double discount;
    private final String costCenter;
    private final double interestRate;
    private int startsAt;
    private StrictRatingManifestStatus status;

    public StrictRatingManifest(
            String code,
            String title,
            int capacity,
            int quantity,
            String source,
            int batchSize,
            String channel,
            double discount,
            String costCenter,
            double interestRate,
            int startsAt,
            StrictRatingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.quantity = quantity;
        this.source = source;
        this.batchSize = batchSize;
        this.channel = channel;
        this.discount = discount;
        this.costCenter = costCenter;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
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

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCostCenter() {
        return costCenter;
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

    public StrictRatingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRatingManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictRatingManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StrictRatingManifestStatus.PENDING || next == StrictRatingManifestStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == StrictRatingManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictRatingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict rating manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) capacity * (double) batchSize * 100.0) / 100.0;
    }

    public StrictRatingManifest copy() {
        return new StrictRatingManifest(
                code,
                title,
                capacity,
                quantity,
                source,
                batchSize,
                channel,
                discount,
                costCenter,
                interestRate,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
