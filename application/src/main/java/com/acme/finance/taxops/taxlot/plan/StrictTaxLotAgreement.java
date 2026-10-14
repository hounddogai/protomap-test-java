package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A strict tax lot agreement as the tax lot team keeps it. */
public final class StrictTaxLotAgreement {
    private String code;
    private String title;
    private String glAccount;
    private final String label;
    private final double fxRate;
    private final List<String> tags;
    private final String ownerId;
    private int startsAt;
    private final String locale;
    private final String source;
    private final int retries;
    private StrictTaxLotAgreementStatus status;

    public StrictTaxLotAgreement(
            String code,
            String title,
            String glAccount,
            String label,
            double fxRate,
            List<String> tags,
            String ownerId,
            int startsAt,
            String locale,
            String source,
            int retries,
            StrictTaxLotAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.label = label;
        this.fxRate = fxRate;
        this.tags = tags;
        this.ownerId = ownerId;
        this.startsAt = startsAt;
        this.locale = locale;
        this.source = source;
        this.retries = retries;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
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

    public String getOwnerId() {
        return ownerId;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public StrictTaxLotAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxLotAgreementStatus status) {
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

    public boolean canMoveTo(StrictTaxLotAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictTaxLotAgreementStatus.REOPENED || next == StrictTaxLotAgreementStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == StrictTaxLotAgreementStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == StrictTaxLotAgreementStatus.REOPENED || next == StrictTaxLotAgreementStatus.ARCHIVED;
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

    public void moveTo(StrictTaxLotAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax lot agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((fxRate + (double) retries) * 100.0) / 100.0;
    }

    public StrictTaxLotAgreement copy() {
        return new StrictTaxLotAgreement(
                code,
                title,
                glAccount,
                label,
                fxRate,
                tags,
                ownerId,
                startsAt,
                locale,
                source,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
