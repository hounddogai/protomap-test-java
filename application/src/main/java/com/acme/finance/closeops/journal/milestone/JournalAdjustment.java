package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A journal adjustment. Its code is unique within a tenant. */
public final class JournalAdjustment {
    private final String code;
    private final String label;
    private final double fxRate;
    private final List<String> tags;
    private String country;
    private double exposure;
    private String currency;
    private final boolean active;
    private int version;
    private final String ownerId;
    private final boolean approved;
    private JournalAdjustmentStatus status;

    public JournalAdjustment(
            String code,
            String label,
            double fxRate,
            List<String> tags,
            String country,
            double exposure,
            String currency,
            boolean active,
            int version,
            String ownerId,
            boolean approved,
            JournalAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.tags = tags;
        this.country = country;
        this.exposure = exposure;
        this.currency = currency;
        this.active = active;
        this.version = version;
        this.ownerId = ownerId;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public boolean isActive() {
        return active;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isApproved() {
        return approved;
    }

    public JournalAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(JournalAdjustmentStatus status) {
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

    public boolean canMoveTo(JournalAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == JournalAdjustmentStatus.RESOLVED || next == JournalAdjustmentStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == JournalAdjustmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) version - exposure) * 100.0) / 100.0;
    }

    public JournalAdjustment copy() {
        return new JournalAdjustment(
                code,
                label,
                fxRate,
                tags,
                country,
                exposure,
                currency,
                active,
                version,
                ownerId,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
