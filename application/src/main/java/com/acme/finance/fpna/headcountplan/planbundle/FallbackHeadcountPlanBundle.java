package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a fallback headcount plan bundle and its current status. */
public final class FallbackHeadcountPlanBundle {
    private String code;
    private final String name;
    private int batchSize;
    private final String description;
    private final List<String> tags;
    private String channel;
    private FallbackHeadcountPlanBundleStatus status;

    public FallbackHeadcountPlanBundle(
            String code,
            String name,
            int batchSize,
            String description,
            List<String> tags,
            String channel,
            FallbackHeadcountPlanBundleStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.description = description;
        this.tags = tags;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public FallbackHeadcountPlanBundleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanBundleStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackHeadcountPlanBundleStatus.GRANTED || next == FallbackHeadcountPlanBundleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == FallbackHeadcountPlanBundleStatus.REVOKED || next == FallbackHeadcountPlanBundleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FallbackHeadcountPlanBundleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback headcount plan bundle", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public FallbackHeadcountPlanBundle copy() {
        return new FallbackHeadcountPlanBundle(code, name, batchSize, description, tags, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
