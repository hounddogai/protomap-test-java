package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;

/** A capped nexus profile as the nexus team keeps it. */
public final class CappedNexusProfile {
    private String code;
    private String name;
    private int startsAt;
    private final String channel;
    private final int createdAt;
    private final boolean visible;
    private final String description;
    private final double margin;
    private final double principal;
    private final String unit;
    private final double interestRate;
    private CappedNexusProfileStatus status;

    public CappedNexusProfile(
            String code,
            String name,
            int startsAt,
            String channel,
            int createdAt,
            boolean visible,
            String description,
            double margin,
            double principal,
            String unit,
            double interestRate,
            CappedNexusProfileStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.channel = channel;
        this.createdAt = createdAt;
        this.visible = visible;
        this.description = description;
        this.margin = margin;
        this.principal = principal;
        this.unit = unit;
        this.interestRate = interestRate;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChannel() {
        return channel;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getDescription() {
        return description;
    }

    public double getMargin() {
        return margin;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CappedNexusProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CappedNexusProfileStatus status) {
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

    public boolean canMoveTo(CappedNexusProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CappedNexusProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CappedNexusProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped nexus profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round((principal + margin) * 100.0) / 100.0;
    }

    public CappedNexusProfile copy() {
        return new CappedNexusProfile(
                code,
                name,
                startsAt,
                channel,
                createdAt,
                visible,
                description,
                margin,
                principal,
                unit,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
