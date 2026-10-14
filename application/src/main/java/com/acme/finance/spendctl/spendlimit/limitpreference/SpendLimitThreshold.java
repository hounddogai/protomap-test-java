package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A spend limit threshold as the spend limit team keeps it. */
public final class SpendLimitThreshold {
    private String code;
    private String label;
    private final List<String> tags;
    private int updatedAt;
    private final int capacity;
    private final double maximum;
    private final double fxRate;
    private String ownerId;
    private final int sequence;
    private SpendLimitThresholdStatus status;

    public SpendLimitThreshold(
            String code,
            String label,
            List<String> tags,
            int updatedAt,
            int capacity,
            double maximum,
            double fxRate,
            String ownerId,
            int sequence,
            SpendLimitThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.updatedAt = updatedAt;
        this.capacity = capacity;
        this.maximum = maximum;
        this.fxRate = fxRate;
        this.ownerId = ownerId;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public SpendLimitThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitThresholdStatus status) {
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

    public boolean canMoveTo(SpendLimitThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SpendLimitThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(((double) capacity - (double) updatedAt) * 100.0) / 100.0;
    }

    public SpendLimitThreshold copy() {
        return new SpendLimitThreshold(
                code,
                label,
                tags,
                updatedAt,
                capacity,
                maximum,
                fxRate,
                ownerId,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
