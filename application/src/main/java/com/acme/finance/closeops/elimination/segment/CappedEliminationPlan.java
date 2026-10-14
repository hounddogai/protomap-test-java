package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A capped elimination plan as the elimination team keeps it. */
public final class CappedEliminationPlan {
    private final String code;
    private String name;
    private String description;
    private String currency;
    private final double threshold;
    private int endsAt;
    private final int tenorDays;
    private final String channel;
    private final Map<String, String> attributes;
    private final double score;
    private CappedEliminationPlanStatus status;

    public CappedEliminationPlan(
            String code,
            String name,
            String description,
            String currency,
            double threshold,
            int endsAt,
            int tenorDays,
            String channel,
            Map<String, String> attributes,
            double score,
            CappedEliminationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.currency = currency;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.attributes = attributes;
        this.score = score;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public CappedEliminationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CappedEliminationPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedEliminationPlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CappedEliminationPlanStatus.WARMING || next == CappedEliminationPlanStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == CappedEliminationPlanStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedEliminationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped elimination plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double effectiveExposure() {
        return Math.round((double) endsAt * (double) tenorDays * 100.0) / 100.0;
    }

    public CappedEliminationPlan copy() {
        return new CappedEliminationPlan(
                code,
                name,
                description,
                currency,
                threshold,
                endsAt,
                tenorDays,
                channel,
                attributes,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
