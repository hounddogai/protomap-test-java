package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One nexus checkpoint, with what the planners need to act on it. */
public final class NexusCheckpoint {
    private String code;
    private String name;
    private final String reviewer;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private int startsAt;
    private final double ratio;
    private final int windowDays;
    private final int quantity;
    private String checksum;
    private final double principal;
    private NexusCheckpointStatus status;

    public NexusCheckpoint(
            String code,
            String name,
            String reviewer,
            Map<String, String> attributes,
            int tenorDays,
            int startsAt,
            double ratio,
            int windowDays,
            int quantity,
            String checksum,
            double principal,
            NexusCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.startsAt = startsAt;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.checksum = checksum;
        this.principal = principal;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getPrincipal() {
        return principal;
    }

    public NexusCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(NexusCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == NexusCheckpointStatus.REOPENED || next == NexusCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == NexusCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(NexusCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double weightedLoad() {
        return Math.round(((double) startsAt - (double) quantity) * 100.0) / 100.0;
    }

    public NexusCheckpoint copy() {
        return new NexusCheckpoint(
                code,
                name,
                reviewer,
                attributes,
                tenorDays,
                startsAt,
                ratio,
                windowDays,
                quantity,
                checksum,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
