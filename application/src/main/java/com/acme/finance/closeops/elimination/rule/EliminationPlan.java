package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;

/** The record of a elimination plan and its current status. */
public final class EliminationPlan {
    private String code;
    private final String name;
    private int version;
    private final double principal;
    private int expiresAt;
    private EliminationPlanStatus status;

    public EliminationPlan(
            String code,
            String name,
            int version,
            double principal,
            int expiresAt,
            EliminationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.principal = principal;
        this.expiresAt = expiresAt;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public EliminationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationPlanStatus status) {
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

    public boolean canMoveTo(EliminationPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == EliminationPlanStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(EliminationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) version + (double) expiresAt) * 100.0) / 100.0;
    }

    public EliminationPlan copy() {
        return new EliminationPlan(code, name, version, principal, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
