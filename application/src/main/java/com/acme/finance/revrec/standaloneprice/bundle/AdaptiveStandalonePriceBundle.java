package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive standalone price bundle. Its code is unique within a tenant. */
public final class AdaptiveStandalonePriceBundle {
    private final String code;
    private String label;
    private String currency;
    private String fiscalPeriod;
    private final List<String> tags;
    private final double minimum;
    private AdaptiveStandalonePriceBundleStatus status;

    public AdaptiveStandalonePriceBundle(
            String code,
            String label,
            String currency,
            String fiscalPeriod,
            List<String> tags,
            double minimum,
            AdaptiveStandalonePriceBundleStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.fiscalPeriod = fiscalPeriod;
        this.tags = tags;
        this.minimum = minimum;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMinimum() {
        return minimum;
    }

    public AdaptiveStandalonePriceBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveStandalonePriceBundleStatus status) {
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

    public boolean canMoveTo(AdaptiveStandalonePriceBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveStandalonePriceBundleStatus.PUBLISHED || next == AdaptiveStandalonePriceBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(AdaptiveStandalonePriceBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive standalone price bundle %s cannot move from %s to %s", code, status, next));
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

    public double measuredValue() {
        return minimum;
    }

    public AdaptiveStandalonePriceBundle copy() {
        return new AdaptiveStandalonePriceBundle(code, label, currency, fiscalPeriod, tags, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
