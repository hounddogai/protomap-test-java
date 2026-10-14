package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One lenient standalone price slot, with what the planners need to act on it. */
public final class LenientStandalonePriceSlot {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final double maximum;
    private final double score;
    private final double interestRate;
    private final String contactEmail;
    private final double discount;
    private final int durationMinutes;
    private final String region;
    private final Map<String, String> attributes;
    private LenientStandalonePriceSlotStatus status;

    public LenientStandalonePriceSlot(
            String code,
            String label,
            String fiscalPeriod,
            double maximum,
            double score,
            double interestRate,
            String contactEmail,
            double discount,
            int durationMinutes,
            String region,
            Map<String, String> attributes,
            LenientStandalonePriceSlotStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.score = score;
        this.interestRate = interestRate;
        this.contactEmail = contactEmail;
        this.discount = discount;
        this.durationMinutes = durationMinutes;
        this.region = region;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getScore() {
        return score;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getDiscount() {
        return discount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getRegion() {
        return region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public LenientStandalonePriceSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LenientStandalonePriceSlotStatus status) {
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

    public boolean canMoveTo(LenientStandalonePriceSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientStandalonePriceSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient standalone price slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient standalone price slot", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveVolume() {
        return Math.round((score - (double) durationMinutes) * 100.0) / 100.0;
    }

    public LenientStandalonePriceSlot copy() {
        return new LenientStandalonePriceSlot(
                code,
                label,
                fiscalPeriod,
                maximum,
                score,
                interestRate,
                contactEmail,
                discount,
                durationMinutes,
                region,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
