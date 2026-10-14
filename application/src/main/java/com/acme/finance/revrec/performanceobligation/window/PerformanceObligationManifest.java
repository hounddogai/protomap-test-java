package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;

/** One performance obligation manifest, with what the planners need to act on it. */
public final class PerformanceObligationManifest {
    private String code;
    private String name;
    private final double cost;
    private int endsAt;
    private final double floorValue;
    private final boolean active;
    private String counterparty;
    private final double approvalLimit;
    private final double principal;
    private final double threshold;
    private String source;
    private PerformanceObligationManifestStatus status;

    public PerformanceObligationManifest(
            String code,
            String name,
            double cost,
            int endsAt,
            double floorValue,
            boolean active,
            String counterparty,
            double approvalLimit,
            double principal,
            double threshold,
            String source,
            PerformanceObligationManifestStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.active = active;
        this.counterparty = counterparty;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.threshold = threshold;
        this.source = source;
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

    public double getCost() {
        return cost;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isActive() {
        return active;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public PerformanceObligationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationManifestStatus status) {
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

    public boolean canMoveTo(PerformanceObligationManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(floorValue * threshold * 100.0) / 100.0;
    }

    public PerformanceObligationManifest copy() {
        return new PerformanceObligationManifest(
                code,
                name,
                cost,
                endsAt,
                floorValue,
                active,
                counterparty,
                approvalLimit,
                principal,
                threshold,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
