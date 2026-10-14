package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return manifest and its current status. */
public final class StatutoryReturnManifest {
    private final String code;
    private final String label;
    private final String glAccount;
    private final boolean active;
    private final double principal;
    private StatutoryReturnManifestStatus status;

    public StatutoryReturnManifest(
            String code,
            String label,
            String glAccount,
            boolean active,
            double principal,
            StatutoryReturnManifestStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.active = active;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isActive() {
        return active;
    }

    public double getPrincipal() {
        return principal;
    }

    public StatutoryReturnManifestStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnManifestStatus status) {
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

    public boolean canMoveTo(StatutoryReturnManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == StatutoryReturnManifestStatus.REJECTED;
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

    public void moveTo(StatutoryReturnManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public StatutoryReturnManifest copy() {
        return new StatutoryReturnManifest(code, label, glAccount, active, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
