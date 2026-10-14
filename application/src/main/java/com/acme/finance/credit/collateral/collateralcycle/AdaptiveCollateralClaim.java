package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One adaptive collateral claim, with what the planners need to act on it. */
public final class AdaptiveCollateralClaim {
    private final String code;
    private String title;
    private final Map<String, String> attributes;
    private String fiscalPeriod;
    private int windowDays;
    private AdaptiveCollateralClaimStatus status;

    public AdaptiveCollateralClaim(
            String code,
            String title,
            Map<String, String> attributes,
            String fiscalPeriod,
            int windowDays,
            AdaptiveCollateralClaimStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.fiscalPeriod = fiscalPeriod;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public AdaptiveCollateralClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCollateralClaimStatus status) {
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

    public boolean canMoveTo(AdaptiveCollateralClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveCollateralClaimStatus.WARMING;
            }
            case WARMING -> {
                return next == AdaptiveCollateralClaimStatus.READY || next == AdaptiveCollateralClaimStatus.STOPPED;
            }
            case READY -> {
                return next == AdaptiveCollateralClaimStatus.DRAINING || next == AdaptiveCollateralClaimStatus.STOPPED;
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

    public void moveTo(AdaptiveCollateralClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive collateral claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double measuredValue() {
        return (double) windowDays;
    }

    public AdaptiveCollateralClaim copy() {
        return new AdaptiveCollateralClaim(code, title, attributes, fiscalPeriod, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
