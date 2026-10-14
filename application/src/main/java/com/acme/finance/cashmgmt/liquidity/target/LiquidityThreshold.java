package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A liquidity threshold. Its code is unique within a tenant. */
public final class LiquidityThreshold {
    private final String code;
    private final String name;
    private final String description;
    private int version;
    private final double maximum;
    private final String externalRef;
    private final List<String> tags;
    private LiquidityThresholdStatus status;

    public LiquidityThreshold(
            String code,
            String name,
            String description,
            int version,
            double maximum,
            String externalRef,
            List<String> tags,
            LiquidityThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.version = version;
        this.maximum = maximum;
        this.externalRef = externalRef;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public LiquidityThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityThresholdStatus status) {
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

    public boolean canMoveTo(LiquidityThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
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
                return next == LiquidityThresholdStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == LiquidityThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "liquidity threshold", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round((double) version * maximum * 100.0) / 100.0;
    }

    public LiquidityThreshold copy() {
        return new LiquidityThreshold(code, name, description, version, maximum, externalRef, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
