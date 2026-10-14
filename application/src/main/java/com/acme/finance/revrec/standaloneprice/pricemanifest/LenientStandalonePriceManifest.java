package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;

/** One lenient standalone price manifest, with what the planners need to act on it. */
public final class LenientStandalonePriceManifest {
    private final String code;
    private String label;
    private final int valueDate;
    private final double threshold;
    private final double minimum;
    private String region;
    private String category;
    private double approvalLimit;
    private LenientStandalonePriceManifestStatus status;

    public LenientStandalonePriceManifest(
            String code,
            String label,
            int valueDate,
            double threshold,
            double minimum,
            String region,
            String category,
            double approvalLimit,
            LenientStandalonePriceManifestStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.threshold = threshold;
        this.minimum = minimum;
        this.region = region;
        this.category = category;
        this.approvalLimit = approvalLimit;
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

    public int getValueDate() {
        return valueDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public LenientStandalonePriceManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientStandalonePriceManifestStatus status) {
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

    public boolean canMoveTo(LenientStandalonePriceManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientStandalonePriceManifestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == LenientStandalonePriceManifestStatus.PUBLISHED || next == LenientStandalonePriceManifestStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LenientStandalonePriceManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientStandalonePriceManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient standalone price manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient standalone price manifest", code);
    }

    public double weightedLoad() {
        return Math.round(approvalLimit * threshold * 100.0) / 100.0;
    }

    public LenientStandalonePriceManifest copy() {
        return new LenientStandalonePriceManifest(
                code,
                label,
                valueDate,
                threshold,
                minimum,
                region,
                category,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
