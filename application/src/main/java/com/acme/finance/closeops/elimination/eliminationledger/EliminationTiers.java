package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;

public final class EliminationTiers {
    private EliminationTiers() {}

    /** Starts a elimination tier in status planned. */
    public static EliminationTier newEliminationTier(String code, String name) {
        return new EliminationTier(code, name, "", new ArrayList<>(), "", 0, "", 0.0, EliminationTierStatus.PLANNED);
    }
}
