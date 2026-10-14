package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One manual amortization profile, with what the planners need to act on it. */
public final class ManualAmortizationProfile {
    private final String code;
    private final String label;
    private int quantity;
    private int sequence;
    private final String region;
    private String externalRef;
    private final String title;
    private final int retries;
    private final String checksum;
    private final double exposure;
    private final List<String> tags;
    private ManualAmortizationProfileStatus status;

    public ManualAmortizationProfile(
            String code,
            String label,
            int quantity,
            int sequence,
            String region,
            String externalRef,
            String title,
            int retries,
            String checksum,
            double exposure,
            List<String> tags,
            ManualAmortizationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.sequence = sequence;
        this.region = region;
        this.externalRef = externalRef;
        this.title = title;
        this.retries = retries;
        this.checksum = checksum;
        this.exposure = exposure;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getRegion() {
        return region;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getExposure() {
        return exposure;
    }

    public List<String> getTags() {
        return tags;
    }

    public ManualAmortizationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAmortizationProfileStatus status) {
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

    public boolean canMoveTo(ManualAmortizationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ManualAmortizationProfileStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ManualAmortizationProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualAmortizationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual amortization profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double projectedVolume() {
        return Math.round(exposure * (double) quantity * 100.0) / 100.0;
    }

    public ManualAmortizationProfile copy() {
        return new ManualAmortizationProfile(
                code,
                label,
                quantity,
                sequence,
                region,
                externalRef,
                title,
                retries,
                checksum,
                exposure,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
