package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;

/** A lenient distribution manifest as the distribution team keeps it. */
public final class LenientDistributionManifest {
    private String code;
    private String title;
    private final String notes;
    private String reviewer;
    private double discount;
    private int expiresAt;
    private final String label;
    private final double principal;
    private final double taxRate;
    private LenientDistributionManifestStatus status;

    public LenientDistributionManifest(
            String code,
            String title,
            String notes,
            String reviewer,
            double discount,
            int expiresAt,
            String label,
            double principal,
            double taxRate,
            LenientDistributionManifestStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.reviewer = reviewer;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.label = label;
        this.principal = principal;
        this.taxRate = taxRate;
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

    public String getNotes() {
        return notes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LenientDistributionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientDistributionManifestStatus status) {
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

    public boolean canMoveTo(LenientDistributionManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientDistributionManifestStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LenientDistributionManifestStatus.REVOKED;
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

    public void moveTo(LenientDistributionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient distribution manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((principal - discount) * 100.0) / 100.0;
    }

    public LenientDistributionManifest copy() {
        return new LenientDistributionManifest(
                code,
                title,
                notes,
                reviewer,
                discount,
                expiresAt,
                label,
                principal,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
