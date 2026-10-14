package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;

/** One tiered nexus profile, with what the planners need to act on it. */
public final class TieredNexusProfile {
    private final String code;
    private String label;
    private double principal;
    private final boolean visible;
    private final String currency;
    private final int valueDate;
    private final String glAccount;
    private final String title;
    private int createdAt;
    private int version;
    private final boolean approved;
    private TieredNexusProfileStatus status;

    public TieredNexusProfile(
            String code,
            String label,
            double principal,
            boolean visible,
            String currency,
            int valueDate,
            String glAccount,
            String title,
            int createdAt,
            int version,
            boolean approved,
            TieredNexusProfileStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.visible = visible;
        this.currency = currency;
        this.valueDate = valueDate;
        this.glAccount = glAccount;
        this.title = title;
        this.createdAt = createdAt;
        this.version = version;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isApproved() {
        return approved;
    }

    public TieredNexusProfileStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNexusProfileStatus status) {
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

    public boolean canMoveTo(TieredNexusProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TieredNexusProfileStatus.READY || next == TieredNexusProfileStatus.STOPPED;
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

    public void moveTo(TieredNexusProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nexus profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) valueDate + (double) version) * 100.0) / 100.0;
    }

    public TieredNexusProfile copy() {
        return new TieredNexusProfile(
                code,
                label,
                principal,
                visible,
                currency,
                valueDate,
                glAccount,
                title,
                createdAt,
                version,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
