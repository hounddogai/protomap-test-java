package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.text.Text;

/** The record of a global nexus digest and its current status. */
public final class GlobalNexusDigest {
    private String code;
    private String title;
    private final int priority;
    private final double weight;
    private final String fiscalPeriod;
    private GlobalNexusDigestStatus status;

    public GlobalNexusDigest(
            String code,
            String title,
            int priority,
            double weight,
            String fiscalPeriod,
            GlobalNexusDigestStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.weight = weight;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getPriority() {
        return priority;
    }

    public double getWeight() {
        return weight;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public GlobalNexusDigestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNexusDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalNexusDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalNexusDigestStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == GlobalNexusDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalNexusDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nexus digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((weight - (double) priority) * 100.0) / 100.0;
    }

    public GlobalNexusDigest copy() {
        return new GlobalNexusDigest(code, title, priority, weight, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
