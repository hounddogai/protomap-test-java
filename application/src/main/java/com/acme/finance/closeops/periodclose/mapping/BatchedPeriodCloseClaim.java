package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched period close claim as the period close team keeps it. */
public final class BatchedPeriodCloseClaim {
    private final String code;
    private String title;
    private final double maximum;
    private final double discount;
    private final String checksum;
    private String channel;
    private final double score;
    private final List<String> tags;
    private final int durationMinutes;
    private BatchedPeriodCloseClaimStatus status;

    public BatchedPeriodCloseClaim(
            String code,
            String title,
            double maximum,
            double discount,
            String checksum,
            String channel,
            double score,
            List<String> tags,
            int durationMinutes,
            BatchedPeriodCloseClaimStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.discount = discount;
        this.checksum = checksum;
        this.channel = channel;
        this.score = score;
        this.tags = tags;
        this.durationMinutes = durationMinutes;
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

    public double getMaximum() {
        return maximum;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BatchedPeriodCloseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPeriodCloseClaimStatus status) {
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

    public boolean canMoveTo(BatchedPeriodCloseClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedPeriodCloseClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPeriodCloseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched period close claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round((maximum + discount) * 100.0) / 100.0;
    }

    public BatchedPeriodCloseClaim copy() {
        return new BatchedPeriodCloseClaim(
                code,
                title,
                maximum,
                discount,
                checksum,
                channel,
                score,
                tags,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
