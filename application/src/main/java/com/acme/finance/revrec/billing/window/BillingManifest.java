package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;

/** A billing manifest. Its code is unique within a tenant. */
public final class BillingManifest {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String channel;
    private final String costCenter;
    private final int startsAt;
    private final double weight;
    private final String glAccount;
    private final double cost;
    private final boolean archived;
    private BillingManifestStatus status;

    public BillingManifest(
            String code,
            String label,
            int expiresAt,
            String channel,
            String costCenter,
            int startsAt,
            double weight,
            String glAccount,
            double cost,
            boolean archived,
            BillingManifestStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.channel = channel;
        this.costCenter = costCenter;
        this.startsAt = startsAt;
        this.weight = weight;
        this.glAccount = glAccount;
        this.cost = cost;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChannel() {
        return channel;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public boolean isArchived() {
        return archived;
    }

    public BillingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BillingManifestStatus status) {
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

    public boolean canMoveTo(BillingManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BillingManifestStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == BillingManifestStatus.PUBLISHED || next == BillingManifestStatus.RETIRED;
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

    public void moveTo(BillingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "billing manifest", code);
    }

    public double netLoad() {
        return Math.round(weight * (double) startsAt * 100.0) / 100.0;
    }

    public BillingManifest copy() {
        return new BillingManifest(
                code,
                label,
                expiresAt,
                channel,
                costCenter,
                startsAt,
                weight,
                glAccount,
                cost,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
