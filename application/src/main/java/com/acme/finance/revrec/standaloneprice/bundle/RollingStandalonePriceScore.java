package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One rolling standalone price score, with what the planners need to act on it. */
public final class RollingStandalonePriceScore {
    private final String code;
    private final String name;
    private final int batchSize;
    private final boolean pinned;
    private final double rate;
    private final double floorValue;
    private final Map<String, String> attributes;
    private final List<String> tags;
    private final int sequence;
    private final String ledgerCode;
    private RollingStandalonePriceScoreStatus status;

    public RollingStandalonePriceScore(
            String code,
            String name,
            int batchSize,
            boolean pinned,
            double rate,
            double floorValue,
            Map<String, String> attributes,
            List<String> tags,
            int sequence,
            String ledgerCode,
            RollingStandalonePriceScoreStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.pinned = pinned;
        this.rate = rate;
        this.floorValue = floorValue;
        this.attributes = attributes;
        this.tags = tags;
        this.sequence = sequence;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRate() {
        return rate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getSequence() {
        return sequence;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public RollingStandalonePriceScoreStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStandalonePriceScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingStandalonePriceScoreStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingStandalonePriceScoreStatus.QUEUED || next == RollingStandalonePriceScoreStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RollingStandalonePriceScoreStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingStandalonePriceScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling standalone price score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netExposure() {
        return Math.round((double) batchSize * rate * 100.0) / 100.0;
    }

    public RollingStandalonePriceScore copy() {
        return new RollingStandalonePriceScore(
                code,
                name,
                batchSize,
                pinned,
                rate,
                floorValue,
                attributes,
                tags,
                sequence,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
