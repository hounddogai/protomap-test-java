package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A seasonal tax lot forecast. Its code is unique within a tenant. */
public final class SeasonalTaxLotForecast {
    private final String code;
    private final String title;
    private final double approvalLimit;
    private final double discount;
    private final List<String> tags;
    private final String costCenter;
    private SeasonalTaxLotForecastStatus status;

    public SeasonalTaxLotForecast(
            String code,
            String title,
            double approvalLimit,
            double discount,
            List<String> tags,
            String costCenter,
            SeasonalTaxLotForecastStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.discount = discount;
        this.tags = tags;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getDiscount() {
        return discount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public SeasonalTaxLotForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalTaxLotForecastStatus status) {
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

    public boolean canMoveTo(SeasonalTaxLotForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SeasonalTaxLotForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == SeasonalTaxLotForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalTaxLotForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal tax lot forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round((discount + approvalLimit) * 100.0) / 100.0;
    }

    public SeasonalTaxLotForecast copy() {
        return new SeasonalTaxLotForecast(code, title, approvalLimit, discount, tags, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
