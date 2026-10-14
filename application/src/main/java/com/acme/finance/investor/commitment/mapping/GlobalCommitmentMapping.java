package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.text.Text;

/** One global commitment mapping, with what the planners need to act on it. */
public final class GlobalCommitmentMapping {
    private String code;
    private String title;
    private String region;
    private final String channel;
    private final boolean visible;
    private final double fxRate;
    private final String category;
    private GlobalCommitmentMappingStatus status;

    public GlobalCommitmentMapping(
            String code,
            String title,
            String region,
            String channel,
            boolean visible,
            double fxRate,
            String category,
            GlobalCommitmentMappingStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.channel = channel;
        this.visible = visible;
        this.fxRate = fxRate;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCategory() {
        return category;
    }

    public GlobalCommitmentMappingStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCommitmentMappingStatus status) {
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

    public boolean canMoveTo(GlobalCommitmentMappingStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalCommitmentMappingStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalCommitmentMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global commitment mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return fxRate;
    }

    public GlobalCommitmentMapping copy() {
        return new GlobalCommitmentMapping(code, title, region, channel, visible, fxRate, category, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
